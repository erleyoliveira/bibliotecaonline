import { Component } from '@angular/core';
import { Autor } from '../dto/autor';
import { AutorService } from '../autor.service';
import { ActivatedRoute, Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { MensagemService } from 'src/app/shared/components/mensagem/mensagem.service';

@Component({
  selector: 'app-autor-consultar',
  templateUrl: './autor-consultar.component.html',
  styleUrls: ['./autor-consultar.component.scss']
})
export class AutorConsultarComponent {

  protected autorForm: FormGroup;

  constructor(private autorService: AutorService,
              private mensagemService: MensagemService,
              private route: ActivatedRoute,
              private formBuilder: FormBuilder,
              private router: Router) {
    this.autorForm = this.formBuilder.group({
      id: [{ value: '', disabled: true }, Validators.required],
      nome: ['', [Validators.required, Validators.maxLength(40)]]
    });
  }

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');

    if (id) {
      this.autorService.consultar(Number(id)).subscribe({
        next: data => this.autorForm.patchValue(data),
        error: err => this.mensagemService.exibir(err.error.mensagensErro, 'danger')
      });
    }
  }

  salvar(): void {
    if (this.autorForm.valid) {
      const autor: Autor = this.autorForm.getRawValue();

      this.autorService.alterar(autor.id!, autor).subscribe({
        next: () => this.mensagemService.exibir('Autor alterado com sucesso!', 'success'),
        error: err => this.mensagemService.exibir(err.error.mensagensErro, 'danger')
      });
    } else {
      this.mensagemService.exibir('Campo obrigatório sem preenchimento!', 'danger');
    }
  }

  excluir(): void {
    const id = this.autorForm.get('id')?.value;

    if (id) {
      this.autorService.excluir(id).subscribe({
        next: () => {
          this.mensagemService.exibir('Autor excluído com sucesso!', 'success');
          this.voltar();
        },
        error: err => this.mensagemService.exibir(err.error.mensagensErro, 'danger')
      });
    }
  }

  voltar(): void {
    this.router.navigate(['/autores/listar']);
  }

}
