import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { VirementService } from '../../services/virement.service';
import { Beneficiary, BeneficiaryService } from '../../services/beneficiary.service';

@Component({
  selector: 'app-virement-form',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="card">
      <h2>Nouveau Virement</h2>
      <div class="form-group">
        <label>Beneficiaire</label>
        <select [(ngModel)]="beneficiaryId">
          <option *ngFor="let b of beneficiaries" [value]="b.id">
            {{ b.nom }} {{ b.prenom }} - {{ b.rib }}
          </option>
        </select>
      </div>
      <div class="form-group">
        <label>RIB Compte Debite</label>
        <input [(ngModel)]="ribCompteDebite" type="text" maxlength="24">
      </div>
      <div class="form-group">
        <label>Montant (DH)</label>
        <input [(ngModel)]="montant" type="number" min="101">
      </div>
      <div class="form-group">
        <label>Description</label>
        <input [(ngModel)]="description" type="text">
      </div>
      <div class="form-group">
        <label>Type</label>
        <select [(ngModel)]="type">
          <option value="NORMAL">NORMAL</option>
          <option value="INSTANTANE">INSTANTANE</option>
        </select>
      </div>
      <button class="btn btn-primary" (click)="submit()">Enregistrer</button>
      <p *ngIf="error" class="error">{{ error }}</p>
    </div>
  `
})
export class VirementFormComponent implements OnInit {
  beneficiaries: Beneficiary[] = [];
  beneficiaryId = '';
  ribCompteDebite = '';
  montant = 101;
  description = '';
  type = 'NORMAL';
  error = '';

  constructor(
    private virementService: VirementService,
    private beneficiaryService: BeneficiaryService,
    private router: Router
  ) {}

  ngOnInit() {
    this.beneficiaryService.getAll().subscribe({
      next: data => {
        this.beneficiaries = data;
        if (data.length > 0) this.beneficiaryId = data[0].id;
      }
    });
  }

  submit() {
    this.virementService.create({
      beneficiaryId: this.beneficiaryId,
      ribCompteDebite: this.ribCompteDebite,
      montant: this.montant,
      description: this.description,
      type: this.type
    }).subscribe({
      next: () => this.router.navigate(['/virements']),
      error: err => this.error = err.error || err.message
    });
  }
}
