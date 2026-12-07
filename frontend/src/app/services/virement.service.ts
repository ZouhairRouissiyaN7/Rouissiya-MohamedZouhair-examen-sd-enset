import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Virement {
  id: string;
  beneficiaryId: string;
  ribCompteDebite: string;
  montant: number;
  description: string;
  date: string;
  type: string;
  etat: string;
}

@Injectable({ providedIn: 'root' })
export class VirementService {
  private base = 'http://localhost:8888/api';

  constructor(private http: HttpClient) {}

  getAll(): Observable<Virement[]> {
    return this.http.get<Virement[]>(`${this.base}/query/virements/all`);
  }

  create(data: Omit<Virement, 'id' | 'etat' | 'date'>): Observable<string> {
    return this.http.post(`${this.base}/commands/virements/create`, { ...data, date: new Date().toISOString().slice(0, 10) }, { responseType: 'text' });
  }

  changeEtat(id: string, etat: string): Observable<string> {
    return this.http.put(`${this.base}/commands/virements/change-etat`, { virementId: id, etat }, { responseType: 'text' });
  }
}
