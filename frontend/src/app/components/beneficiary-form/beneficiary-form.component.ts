import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { BeneficiaryService } from '../../services/beneficiary.service';

@Component({
  selector: 'app-beneficiary-form',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="card">
      <h2>Nouveau Beneficiaire</h2>
      <div class="form-group">
        <label>Nom</label>
        <input [(ngModel)]="nom" type="text">
      </div>
      <div class="form-group">
        <label>Prenom</label>
        <input [(ngModel)]="prenom" type="text">
      </div>
      <div class="form-group">
        <label>RIB (24 caracteres)</label>
        <input [(ngModel)]="rib" type="text" maxlength="24">
      </div>
      <div class="form-group">
        <label>Type</label>
        <select [(ngModel)]="type">
          <option value="PHYSIQUE">PHYSIQUE</option>
          <option value="MORALE">MORALE</option>
        </select>
      </div>
      <button class="btn btn-primary" (click)="submit()">Enregistrer</button>
      <p *ngIf="error" class="error">{{ error }}</p>
    </div>
  `
})
export class BeneficiaryFormComponent {
  nom = '';
  prenom = '';
  rib = '';
  type = 'PHYSIQUE';
  error = '';

  constructor(
    private service: BeneficiaryService,
    private router: Router
  ) {}

  submit() {
    this.service.create({ nom: this.nom, prenom: this.prenom, rib: this.rib, type: this.type })
      .subscribe({
        next: () => this.router.navigate(['/beneficiaries']),
        error: err => this.error = err.error || err.message
      });
  }
}
