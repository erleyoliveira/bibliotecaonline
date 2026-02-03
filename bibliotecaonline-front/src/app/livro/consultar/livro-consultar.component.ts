import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { LivroService } from '../livro.service';
import { ActivatedRoute, Router } from '@angular/router';
import { Livro } from '../dto/livro';
import { map, Observable } from 'rxjs';
import { Autor } from 'src/app/autor/dto/autor';
import { Assunto } from 'src/app/assunto/dto/assunto';
import { AutorService } from 'src/app/autor/autor.service';
import { AssuntoService } from 'src/app/assunto/assunto.service';
import { MensagemService } from 'src/app/shared/components/mensagem/mensagem.service';

@Component({
  selector: 'app-livro-consultar',
  templateUrl: './livro-consultar.component.html',
  styleUrls: ['./livro-consultar.component.scss']
})
export class LivroConsultarComponent {

  protected livroForm: FormGroup;
  protected autores$!: Observable<Autor[]>;
  protected assuntos$!: Observable<Assunto[]>;

  constructor(private livroService: LivroService,
              private autorService: AutorService,
              private assuntoService: AssuntoService,
              private mensagemService: MensagemService,
              private route: ActivatedRoute,
              private formBuilder: FormBuilder,
              private router: Router) {
    this.livroForm = this.formBuilder.group({
      id: [{ value: '', disabled: true }, Validators.required],
      titulo: ['', [Validators.required, Validators.maxLength(40)]],
      editora: ['', [Validators.required, Validators.maxLength(40)]],
      edicao: ['', [Validators.required, Validators.min(1), Validators.max(99), Validators.maxLength(2)]],
      anoPublicacao: ['', [
        Validators.required,
        Validators.maxLength(4),
        Validators.min(1),
        Validators.max(new Date().getFullYear())
      ]],
      valor: ['', [Validators.required, Validators.maxLength(7)]],
      autores: [[], Validators.required],
      assuntos: [[], Validators.required]
    });
  }

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');

    if (id) {
      this.livroService.consultar(Number(id)).subscribe({
        next: data => this.livroForm.patchValue(data),
        error: err => this.mensagemService.exibir(err.error.mensagensErro, 'danger')
      });
    }

    this.autores$ = this.autorService.listar(0, true).pipe(map(data => data.content));
    this.assuntos$ = this.assuntoService.listar(0, true).pipe(map(data => data.content));
  }

  salvar(): void {
    if (this.livroForm.valid) {
      const livro: Livro = this.livroForm.getRawValue();

      this.livroService.alterar(livro.id!, livro).subscribe({
        next: () => this.mensagemService.exibir('Livro alterado com sucesso!', 'success'),
        error: err => this.mensagemService.exibir(err.error.mensagensErro, 'danger')
      });
    } else {
      this.mensagemService.exibir('Campo obrigatório sem preenchimento!', 'danger');
    }
  }

  excluir(): void {
    const id = this.livroForm.get('id')?.value;

    if (id) {
      this.livroService.excluir(id).subscribe({
        next: () => {
          this.mensagemService.exibir('Livro excluído com sucesso!', 'success');
          this.voltar();
        },
        error: err => this.mensagemService.exibir(err.error.mensagensErro, 'danger')
      });
    }
  }

  voltar(): void {
    this.router.navigate(['/livros/listar']);
  }

}
