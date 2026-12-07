import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Beneficiary {
  id: string;
  nom: string;
  prenom: string;
  rib: string;
  type: string;
}

@Injectable({ providedIn: 'root' })
export class BeneficiaryService {
  private base = 'http://localhost:8888/api';

  constructor(private http: HttpClient) {}

  getAll(): Observable<Beneficiary[]> {
    return this.http.get<Beneficiary[]>(`${this.base}/query/beneficiaries/all`);
  }

  getById(id: string): Observable<Beneficiary> {
    return this.http.get<Beneficiary>(`${this.base}/query/beneficiaries/${id}`);
  }

  create(data: Omit<Beneficiary, 'id'>): Observable<string> {
    return this.http.post(`${this.base}/commands/beneficiaries/create`, data, { responseType: 'text' });
  }

  update(id: string, data: Omit<Beneficiary, 'id'>): Observable<string> {
    return this.http.put(`${this.base}/commands/beneficiaries/update`, { beneficiaryId: id, ...data }, { responseType: 'text' });
  }
}
