import { Component } from '@angular/core';
import { Livro } from '../dto/livro';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { LivroService } from '../livro.service';
import { Router } from '@angular/router';
import { AutorService } from 'src/app/autor/autor.service';
import { AssuntoService } from 'src/app/assunto/assunto.service';
import { Autor } from 'src/app/autor/dto/autor';
import { Assunto } from 'src/app/assunto/dto/assunto';
import { map, Observable } from 'rxjs';
import { MensagemService } from 'src/app/shared/components/mensagem/mensagem.service';

@Component({
  selector: 'app-livro-incluir',
  templateUrl: './livro-incluir.component.html',
  styleUrls: ['./livro-incluir.component.scss']
})
export class LivroIncluirComponent {

  protected livroForm: FormGroup;
  protected autores$!: Observable<Autor[]>;
  protected assuntos$!: Observable<Assunto[]>;

  constructor(private livroService: LivroService,
              private autorService: AutorService,
              private assuntoService: AssuntoService,
              private mensagemService: MensagemService,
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
    this.autores$ = this.autorService.listar(0, true).pipe(map(data => data.content));
    this.assuntos$ = this.assuntoService.listar(0, true).pipe(map(data => data.content));
  }

  salvar(): void {
    if (this.livroForm.valid) {
      const livro: Livro = this.livroForm.getRawValue();
      
      this.livroService.incluir(livro).subscribe({
        next: data => {
          this.mensagemService.exibir('Livro salvo com sucesso!', 'success')
          this.router.navigate([`/livros/${data.id}`]);
        },
        error: err => this.mensagemService.exibir(err.error.mensagensErro, 'danger')
      });
    } else {
      this.mensagemService.exibir('Campo obrigatório sem preenchimento!', 'danger');
    }
  }

  cancelar(): void {
    this.router.navigate(['/livros/listar']);
  }

}
