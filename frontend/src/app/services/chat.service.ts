import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class ChatService {
  private base = 'http://localhost:8888/api';

  constructor(private http: HttpClient) {}

  chat(message: string): Observable<{ reply: string }> {
    return this.http.post<{ reply: string }>(`${this.base}/chat`, { message });
  }
}
