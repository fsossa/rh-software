import { CommonModule } from '@angular/common';
import { HttpClient, HttpClientModule } from '@angular/common/http';
import { Component, OnInit, inject } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';

interface Collaborateur {
  id?: number;
  nom: string;
  prenom: string;
  email: string;
  telephone: string;
  service: 'NETTOYAGE' | 'JARDINAGE' | 'BRICOLAGE';
  typeContrat: 'CDI' | 'CDD' | 'INTERIM';
  dateEmbauche: string;
  actif: boolean;
}

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, HttpClientModule, ReactiveFormsModule],
  templateUrl: './app.component.html'
})
export class AppComponent implements OnInit {
  private readonly http = inject(HttpClient);
  private readonly fb = inject(FormBuilder);

  collaborateurs: Collaborateur[] = [];
  readonly api = 'http://localhost:8080/api/collaborateurs';

  form = this.fb.nonNullable.group({
    nom: ['', Validators.required],
    prenom: ['', Validators.required],
    email: ['', [Validators.required, Validators.email]],
    telephone: ['', Validators.required],
    service: ['NETTOYAGE' as const, Validators.required],
    typeContrat: ['CDI' as const, Validators.required],
    dateEmbauche: [new Date().toISOString().slice(0, 10), Validators.required],
    actif: [true, Validators.required]
  });

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.http.get<Collaborateur[]>(this.api).subscribe(data => {
      this.collaborateurs = data;
    });
  }

  submit(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    this.http.post<Collaborateur>(this.api, this.form.getRawValue()).subscribe(() => {
      this.form.patchValue({
        nom: '',
        prenom: '',
        email: '',
        telephone: ''
      });
      this.load();
    });
  }

  delete(id?: number): void {
    if (!id) {
      return;
    }
    this.http.delete(`${this.api}/${id}`).subscribe(() => this.load());
  }
}
