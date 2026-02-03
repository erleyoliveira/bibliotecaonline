import { Injectable } from '@angular/core';
import { Subject } from 'rxjs';

export interface InfoMensagem {
  texto: string | string[];
  tipo: 'success' | 'danger' | 'info';
}

@Injectable({ providedIn: 'root' })
export class MensagemService {
  
  private mensagem = new Subject<InfoMensagem | null>();
  mensagem$ = this.mensagem.asObservable();

  exibir(texto: string | string[], tipo: 'success' | 'danger' | 'info' = 'success') {
    this.mensagem.next({ texto, tipo });
    
    setTimeout(() => {
      this.limpar();
    }, 5000);
  }

  limpar() {
    this.mensagem.next(null);
  }
}