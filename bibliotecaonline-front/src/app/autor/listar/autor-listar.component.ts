import { Component } from '@angular/core';
import { AutorService } from '../autor.service';
import { Autor } from '../dto/autor';
import { Router } from '@angular/router';
import { MensagemService } from 'src/app/shared/components/mensagem/mensagem.service';

@Component({
  selector: 'app-autor-listar',
  templateUrl: './autor-listar.component.html',
  styleUrls: ['./autor-listar.component.scss']
})
export class AutorListarComponent {

  protected autores: Autor[] = [];
  protected pagina = 0;
  protected totalElementos = 0;

  constructor(private autorService: AutorService, private mensagemService: MensagemService, private router: Router) { }

  ngOnInit(): void {
    this.listar();
  }

  listar() : void {
    if (!this.pagina) {
      this.pagina = 0;
    }
    
    this.autorService.listar(this.pagina, false).subscribe(data => {
      this.autores = data.content;
      this.totalElementos = data.totalElements;
    });
  }

  incluir(): void {
    this.router.navigate(['/autores/incluir']);
  }

  consultar(id: any): void {
    this.router.navigate(['/autores', id]);
  }

  excluir(id: any): void {
    if (id) {
      this.autorService.excluir(id).subscribe({
        next: () => {
          this.mensagemService.exibir('Autor excluído com sucesso!', 'success');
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
