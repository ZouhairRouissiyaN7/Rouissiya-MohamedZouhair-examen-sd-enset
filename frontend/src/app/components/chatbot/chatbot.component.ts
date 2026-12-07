import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ChatService } from '../../services/chat.service';

interface Message {
  text: string;
  type: 'user' | 'bot';
}

@Component({
  selector: 'app-chatbot',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <h2>Assistant Bancaire</h2>
    <div class="chat-box" #chatBox>
      <div *ngFor="let m of messages" class="message" [ngClass]="m.type">
        {{ m.text }}
      </div>
    </div>
    <div class="chat-input">
      <input
        [(ngModel)]="input"
        (keyup.enter)="send()"
        placeholder="Posez votre question..."
        [disabled]="loading">
      <button class="btn btn-primary" (click)="send()" [disabled]="loading || !input.trim()">
        {{ loading ? '...' : 'Envoyer' }}
      </button>
    </div>
  `
})
export class ChatbotComponent {
  messages: Message[] = [];
  input = '';
  loading = false;

  constructor(private chatService: ChatService) {}

  send() {
    const text = this.input.trim();
    if (!text) return;
    this.messages.push({ text, type: 'user' });
    this.input = '';
    this.loading = true;
    this.chatService.chat(text).subscribe({
      next: res => {
        this.messages.push({ text: res.reply, type: 'bot' });
        this.loading = false;
      },
      error: err => {
        this.messages.push({ text: 'Erreur: ' + err.message, type: 'bot' });
        this.loading = false;
      }
    });
  }
}
