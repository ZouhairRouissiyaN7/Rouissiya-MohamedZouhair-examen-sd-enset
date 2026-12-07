import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { Virement, VirementService } from '../../services/virement.service';
import { KeycloakService } from 'keycloak-angular';

@Component({
  selector: 'app-virements',
  standalone: true,
  imports: [CommonModule, RouterLink],
  template: `
    <h2>Virements</h2>
    <a routerLink="/virements/new" class="btn btn-primary" *ngIf="isAdmin">Nouveau virement</a>
    <table>
      <thead>
        <tr>
          <th>Montant</th>
          <th>Description</th>
          <th>Type</th>
          <th>Etat</th>
          <th>Date</th>
          <th *ngIf="isAdmin">Actions</th>
        </tr>
      </thead>
      <tbody>
        <tr *ngFor="let v of virements">
          <td>{{ v.montant }} DH</td>
          <td>{{ v.description }}</td>
          <td>{{ v.type }}</td>
          <td>{{ v.etat }}</td>
          <td>{{ v.date }}</td>
          <td *ngIf="isAdmin">
            <button class="btn btn-primary" (click)="execute(v.id)" *ngIf="v.etat === 'PENDING'">Executer</button>
            <button class="btn btn-danger" (click)="cancel(v.id)" *ngIf="v.etat === 'PENDING'">Annuler</button>
          </td>
        </tr>
      </tbody>
    </table>
    <p *ngIf="error" class="error">{{ error }}</p>
  `
})
export class VirementsComponent implements OnInit {
  virements: Virement[] = [];
  isAdmin = false;
  error = '';

  constructor(
    private service: VirementService,
    private keycloak: KeycloakService
  ) {}

  ngOnInit() {
    this.isAdmin = this.keycloak.getUserRoles().includes('ADMIN');
    this.load();
  }

  load() {
    this.service.getAll().subscribe({
      next: data => this.virements = data,
      error: err => this.error = err.message
    });
  }

  execute(id: string) {
    this.service.changeEtat(id, 'EXECUTED').subscribe({ next: () => this.load() });
  }

  cancel(id: string) {
    this.service.changeEtat(id, 'CANCELED').subscribe({ next: () => this.load() });
  }
}
