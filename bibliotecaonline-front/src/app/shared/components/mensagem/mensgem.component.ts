import { Component } from "@angular/core";
import { MensagemService } from "./mensagem.service";

@Component({
  selector: 'app-mensagem',
  template: `
    <div *ngIf="msg$ | async as msg" 
         [class]="'alert alert-' + msg.tipo + ' toast-container'" role="alert">
      <span *ngIf="!isLista(msg.texto)">{{ msg.texto }}</span>

      <ul *ngIf="isLista(msg.texto)" class="mb-0">
        <li *ngFor="let item of asLista(msg.texto)">{{ item }}</li>
      </ul>
    </div>
  `,
  styles: [`
    .toast-container {
      position: fixed;
      top: 20px;
      right: 20px;
      z-index: 10000;
      min-width: 300px;
      box-shadow: 0 4px 12px rgba(0,0,0,0.15);
    }
  `]
})
export class MensagemComponent {
  
  msg$ = this.mensagemService.mensagem$;
  
  constructor(private mensagemService: MensagemService) {}

  isLista(valor: any): boolean {
    return Array.isArray(valor);
  }

  asLista(valor: string | string[]): string[] {
    return valor as string[];
  }
}