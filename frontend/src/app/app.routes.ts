import { Routes } from '@angular/router';
import { authGuard } from './guards/auth.guard';
import { BeneficiariesComponent } from './components/beneficiaries/beneficiaries.component';
import { BeneficiaryFormComponent } from './components/beneficiary-form/beneficiary-form.component';
import { VirementsComponent } from './components/virements/virements.component';
import { VirementFormComponent } from './components/virement-form/virement-form.component';
import { ChatbotComponent } from './components/chatbot/chatbot.component';

export const routes: Routes = [
  { path: '', redirectTo: 'beneficiaries', pathMatch: 'full' },
  {
    path: 'beneficiaries',
    component: BeneficiariesComponent,
    canActivate: [authGuard],
    data: { roles: ['USER', 'ADMIN'] }
  },
  {
    path: 'beneficiaries/new',
    component: BeneficiaryFormComponent,
    canActivate: [authGuard],
    data: { roles: ['ADMIN'] }
  },
  {
    path: 'virements',
    component: VirementsComponent,
    canActivate: [authGuard],
    data: { roles: ['USER', 'ADMIN'] }
  },
  {
    path: 'virements/new',
    component: VirementFormComponent,
    canActivate: [authGuard],
    data: { roles: ['ADMIN'] }
  },
  {
    path: 'chatbot',
    component: ChatbotComponent,
    canActivate: [authGuard],
    data: { roles: ['USER', 'ADMIN'] }
  }
];
