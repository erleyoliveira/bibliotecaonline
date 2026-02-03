import { Component } from '@angular/core';
import { Assunto } from '../dto/assunto';
import { AssuntoService } from '../assunto.service';
import { Router } from '@angular/router';
import { MensagemService } from 'src/app/shared/components/mensagem/mensagem.service';

@Component({
  selector: 'app-assunto-listar',
  templateUrl: './assunto-listar.component.html',
  styleUrls: ['./assunto-listar.component.scss']
})
export class AssuntoListarComponent {

  protected assuntos: Assunto[] = [];
  protected pagina = 0;
  protected totalElementos = 0;

  constructor(private assuntoService: AssuntoService, private mensagemService: MensagemService, private router: Router) { }

  ngOnInit(): void {
    this.listar();
  }

  listar() : void {
    if (!this.pagina) {
      this.pagina = 0;
    }

    this.assuntoService.listar(this.pagina, false).subscribe({
      next: data => {
        this.assuntos = data.content;
        this.totalElementos = data.totalElements;
      },
      error: err => this.mensagemService.exibir(err.error.mensagensErro, 'danger')
    });
  }

  incluir(): void {
    this.router.navigate(['/assuntos/incluir']);
  }

  consultar(id: any): void {
    this.router.navigate(['/assuntos', id]);
  }

  excluir(id: any): void {
    if (id) {
      this.assuntoService.excluir(id).subscribe({
        next: () => {
          this.mensagemService.exibir('Assunto excluído com sucesso!', 'success');
          this.listar();
        },
        error: err => this.mensagemService.exibir(err.error.mensagensErro, 'danger')
      });
    }
  }
  
  onPageChange(event: number) {
    this.pagina = event - 1;
    this.listar();
  }

}
