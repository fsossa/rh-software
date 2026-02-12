import { CommonModule } from '@angular/common';
import { HttpClient, HttpClientModule, HttpHeaders } from '@angular/common/http';
import { Component, OnInit, inject } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';

interface AuthResponse { token: string; username: string; role: string; }
interface Collaborateur { id?: number; nom: string; prenom: string; email: string; telephone: string; service: 'NETTOYAGE'|'JARDINAGE'|'BRICOLAGE'; typeContrat: 'CDI'|'CDD'|'INTERIM'; dateEmbauche: string; actif: boolean; }
interface Dashboard { totalCollaborateurs: number; collaborateursActifs: number; absencesEnAttente: number; interventionsSemaine: number; masseSalariale: number; }
type Tab = 'dashboard'|'collaborateurs'|'contrats'|'absences'|'planning'|'paie';

@Component({ selector: 'app-root', standalone: true, imports: [CommonModule, HttpClientModule, ReactiveFormsModule], templateUrl: './app.component.html' })
export class AppComponent implements OnInit {
  private readonly http = inject(HttpClient);
  private readonly fb = inject(FormBuilder);

  readonly api = 'http://localhost:8080/api';
  token = localStorage.getItem('jwt') ?? '';
  username = localStorage.getItem('username') ?? '';
  role = localStorage.getItem('role') ?? '';

  activeTab: Tab = 'dashboard';
  dashboard: Dashboard | null = null;
  collaborateurs: Collaborateur[] = [];
  contrats: any[] = [];
  absences: any[] = [];
  plannings: any[] = [];
  paies: any[] = [];
  errorMessage = '';

  loginForm = this.fb.nonNullable.group({ username: ['rhadmin', Validators.required], password: ['rhadmin123', Validators.required] });
  collaborateurForm = this.fb.nonNullable.group({ nom: ['', Validators.required], prenom: ['', Validators.required], email: ['', [Validators.required, Validators.email]], telephone: ['', Validators.required], service: ['NETTOYAGE' as const, Validators.required], typeContrat: ['CDI' as const, Validators.required], dateEmbauche: [new Date().toISOString().slice(0, 10), Validators.required], actif: [true, Validators.required] });
  contratForm = this.fb.nonNullable.group({ collaborateurId: [1, Validators.required], typeContrat: ['CDI' as const, Validators.required], salaireMensuel: [1700, Validators.required], dateDebut: [new Date().toISOString().slice(0, 10), Validators.required], dateFin: [''] });
  absenceForm = this.fb.nonNullable.group({ collaborateurId: [1, Validators.required], type: ['CONGE_PAYE', Validators.required], status: ['EN_ATTENTE', Validators.required], dateDebut: [new Date().toISOString().slice(0, 10), Validators.required], dateFin: [new Date().toISOString().slice(0, 10), Validators.required], commentaire: [''] });
  planningForm = this.fb.nonNullable.group({ collaborateurId: [1, Validators.required], dateIntervention: [new Date().toISOString().slice(0, 10), Validators.required], heureDebut: ['08:00', Validators.required], heureFin: ['12:00', Validators.required], mission: ['Nettoyage bureaux', Validators.required], lieu: ['Bordeaux', Validators.required] });
  paieForm = this.fb.nonNullable.group({ collaborateurId: [1, Validators.required], mois: ['2026-02', Validators.required], salaireBase: [1700, Validators.required], primes: [120, Validators.required], retenues: [45, Validators.required] });

  ngOnInit(): void { if (this.isAuthenticated()) { this.refreshAll(); } }
  isAuthenticated(): boolean { return this.token.length > 0; }
  headers(): { headers: HttpHeaders } { return { headers: new HttpHeaders({ Authorization: `Bearer ${this.token}` }) }; }

  login(): void {
    if (this.loginForm.invalid) return;
    this.errorMessage = '';
    this.http.post<AuthResponse>(`${this.api}/auth/login`, this.loginForm.getRawValue()).subscribe({
      next: res => { this.token = res.token; this.username = res.username; this.role = res.role; localStorage.setItem('jwt', this.token); localStorage.setItem('username', this.username); localStorage.setItem('role', this.role); this.refreshAll(); },
      error: err => {
        if (err?.status === 0) {
          this.errorMessage = 'Backend inaccessible ou CORS bloque (verifie http://localhost:8080)';
          return;
        }
        this.errorMessage = err?.error?.message || 'Login invalide';
      }
    });
  }

  logout(): void { this.token=''; this.username=''; this.role=''; localStorage.removeItem('jwt'); localStorage.removeItem('username'); localStorage.removeItem('role'); }
  selectTab(tab: Tab): void { this.activeTab = tab; }

  refreshAll(): void { this.loadDashboard(); this.loadCollaborateurs(); this.loadContrats(); this.loadAbsences(); this.loadPlannings(); this.loadPaies(); }
  loadDashboard(): void { this.http.get<Dashboard>(`${this.api}/dashboard`, this.headers()).subscribe(data => this.dashboard = data); }
  loadCollaborateurs(): void { this.http.get<Collaborateur[]>(`${this.api}/collaborateurs`, this.headers()).subscribe(data => this.collaborateurs = data); }
  addCollaborateur(): void { if (this.collaborateurForm.invalid) return; this.http.post(`${this.api}/collaborateurs`, this.collaborateurForm.getRawValue(), this.headers()).subscribe(() => { this.collaborateurForm.patchValue({ nom: '', prenom: '', email: '', telephone: '' }); this.loadCollaborateurs(); this.loadDashboard(); }); }
  deleteCollaborateur(id?: number): void { if (!id) return; this.http.delete(`${this.api}/collaborateurs/${id}`, this.headers()).subscribe(() => { this.loadCollaborateurs(); this.loadDashboard(); }); }

  loadContrats(): void { this.http.get<any[]>(`${this.api}/contrats`, this.headers()).subscribe(data => this.contrats = data); }
  addContrat(): void {
    if (this.contratForm.invalid) return;
    const payload: { [key: string]: unknown } = { ...this.contratForm.getRawValue() };
    if (!payload['dateFin']) {
      delete payload['dateFin'];
    }
    this.http.post(`${this.api}/contrats`, payload, this.headers()).subscribe(() => this.loadContrats());
  }
  deleteContrat(id?: number): void { if (!id) return; this.http.delete(`${this.api}/contrats/${id}`, this.headers()).subscribe(() => this.loadContrats()); }

  loadAbsences(): void { this.http.get<any[]>(`${this.api}/absences`, this.headers()).subscribe(data => this.absences = data); }
  addAbsence(): void { if (this.absenceForm.invalid) return; this.http.post(`${this.api}/absences`, this.absenceForm.getRawValue(), this.headers()).subscribe(() => { this.loadAbsences(); this.loadDashboard(); }); }
  deleteAbsence(id?: number): void { if (!id) return; this.http.delete(`${this.api}/absences/${id}`, this.headers()).subscribe(() => { this.loadAbsences(); this.loadDashboard(); }); }

  loadPlannings(): void { this.http.get<any[]>(`${this.api}/plannings`, this.headers()).subscribe(data => this.plannings = data); }
  addPlanning(): void { if (this.planningForm.invalid) return; this.http.post(`${this.api}/plannings`, this.planningForm.getRawValue(), this.headers()).subscribe(() => { this.loadPlannings(); this.loadDashboard(); }); }
  deletePlanning(id?: number): void { if (!id) return; this.http.delete(`${this.api}/plannings/${id}`, this.headers()).subscribe(() => { this.loadPlannings(); this.loadDashboard(); }); }

  loadPaies(): void { this.http.get<any[]>(`${this.api}/paies`, this.headers()).subscribe(data => this.paies = data); }
  addPaie(): void { if (this.paieForm.invalid) return; this.http.post(`${this.api}/paies`, this.paieForm.getRawValue(), this.headers()).subscribe(() => { this.loadPaies(); this.loadDashboard(); }); }
  deletePaie(id?: number): void { if (!id) return; this.http.delete(`${this.api}/paies/${id}`, this.headers()).subscribe(() => { this.loadPaies(); this.loadDashboard(); }); }
}
