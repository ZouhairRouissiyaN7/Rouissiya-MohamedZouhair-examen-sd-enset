import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { Beneficiary, BeneficiaryService } from '../../services/beneficiary.service';
import { KeycloakService } from 'keycloak-angular';

@Component({
  selector: 'app-beneficiaries',
  standalone: true,
  imports: [CommonModule, RouterLink],
  template: `
    <h2>Beneficiaires</h2>
    <a routerLink="/beneficiaries/new" class="btn btn-primary" *ngIf="isAdmin">Ajouter</a>
    <table>
      <thead>
        <tr>
          <th>Nom</th>
          <th>Prenom</th>
          <th>RIB</th>
          <th>Type</th>
        </tr>
      </thead>
      <tbody>
        <tr *ngFor="let b of beneficiaries">
          <td>{{ b.nom }}</td>
          <td>{{ b.prenom }}</td>
          <td>{{ b.rib }}</td>
          <td>{{ b.type }}</td>
        </tr>
      </tbody>
    </table>
    <p *ngIf="error" class="error">{{ error }}</p>
  `
})
export class BeneficiariesComponent implements OnInit {
  beneficiaries: Beneficiary[] = [];
  isAdmin = false;
  error = '';

  constructor(
    private service: BeneficiaryService,
    private keycloak: KeycloakService
  ) {}

  ngOnInit() {
    this.isAdmin = this.keycloak.getUserRoles().includes('ADMIN');
    this.service.getAll().subscribe({
      next: data => this.beneficiaries = data,
      error: err => this.error = err.message
    });
  }
}
