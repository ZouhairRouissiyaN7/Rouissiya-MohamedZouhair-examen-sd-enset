import { Component, OnInit } from '@angular/core';
import { RouterOutlet, RouterLink, RouterLinkActive } from '@angular/router';
import { CommonModule } from '@angular/common';
import { KeycloakService } from 'keycloak-angular';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, RouterLink, RouterLinkActive, CommonModule],
  template: `
    <nav>
      <a routerLink="/beneficiaries" routerLinkActive="active">Beneficiaires</a>
      <a routerLink="/virements" routerLinkActive="active">Virements</a>
      <a routerLink="/chatbot" routerLinkActive="active">Chatbot</a>
      <span class="spacer"></span>
      <span style="color:white; margin-right:10px">{{ username }}</span>
      <button *ngIf="isLoggedIn" (click)="logout()">Deconnexion</button>
      <button *ngIf="!isLoggedIn" (click)="login()">Connexion</button>
    </nav>
    <div class="container">
      <router-outlet></router-outlet>
    </div>
  `
})
export class AppComponent implements OnInit {
  isLoggedIn = false;
  username = '';

  constructor(private keycloak: KeycloakService) {}

  async ngOnInit() {
    this.isLoggedIn = await this.keycloak.isLoggedIn();
    if (this.isLoggedIn) {
      const profile = await this.keycloak.loadUserProfile();
      this.username = profile.username || '';
    }
  }

  login() {
    this.keycloak.login();
  }

  logout() {
    this.keycloak.logout(window.location.origin);
  }
}
