import { Component } from '@angular/core';
import { Livro } from '../dto/livro';
import { LivroService } from '../livro.service';
import { Router } from '@angular/router';
import { RelatorioService } from 'src/app/relatorio/relatorio.service';
import { MensagemService } from 'src/app/shared/components/mensagem/mensagem.service';

@Component({
  selector: 'app-livro-listar',
  templateUrl: './livro-listar.component.html',
  styleUrls: ['./livro-listar.component.scss']
})
export class LivroListarComponent {

  protected livros: Livro[] = [];
  protected pagina = 0;
  protected totalElementos = 0;

  constructor(private livroService: LivroService,
              private relatorioService: RelatorioService,
              private mensagemService: MensagemService,
              private router: Router) { }

  ngOnInit(): void {
    this.listar();
  }

  listar() : void {
    if (!this.pagina) {
      this.pagina = 0;
    }
    
    this.livroService.listar(this.pagina).subscribe({
      next: data => {
        this.livros = data.content;
        this.totalElementos = data.totalElements;
      },
      error: err => this.mensagemService.exibir(err.error.mensagensErro, 'danger')
    });
  }

  incluir(): void {
    this.router.navigate(['/livros/incluir']);
  }

  consultar(id: any): void {
    this.router.navigate(['/livros', id]);
  }

  excluir(id: any): void {
    if (id) {
      this.livroService.excluir(id).subscribe({
        next: () => {
          this.mensagemService.exibir('Livro excluído com sucesso!', 'success');
          this.listar();
        },
        error: err => this.mensagemService.exibir(err.error.mensagensErro, 'danger')
      });
    }
  }

  exportarRelatorio(): void {
    this.relatorioService.exportarRelatorio().subscribe({
      next: (blob) => {
        const url = window.URL.createObjectURL(blob);
        const a = document.createElement('a');
        a.href = url;
        a.download = 'relatorio_livros.pdf';
        a.click();
        window.URL.revokeObjectURL(url);
      },
      error: err => this.mensagemService.exibir(err.error.mensagensErro, 'danger')
    });
  }
  
  onPageChange(event: number) {
    this.pagina = event - 1;
    this.listar();
  }

}
