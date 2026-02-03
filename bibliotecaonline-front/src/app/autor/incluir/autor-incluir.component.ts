import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { AutorService } from '../autor.service';
import { Router } from '@angular/router';
import { Autor } from '../dto/autor';
import { MensagemService } from 'src/app/shared/components/mensagem/mensagem.service';

@Component({
  selector: 'app-autor-incluir',
  templateUrl: './autor-incluir.component.html',
  styleUrls: ['./autor-incluir.component.scss']
})
export class AutorIncluirComponent {

  protected autorForm: FormGroup;

  constructor(private autorService: AutorService,
              private mensagemService: MensagemService,
              private formBuilder: FormBuilder,
              private router: Router) {
    this.autorForm = this.formBuilder.group({
      id: [{ value: '', disabled: true }, Validators.required],
      nome: ['', [Validators.required, Validators.maxLength(40)]]
    });
  }

  salvar(): void {
    if (this.autorForm.valid) {
      const autor: Autor = this.autorForm.getRawValue();

      this.autorService.incluir(autor).subscribe({
        next: data => {
          this.mensagemService.exibir('Autor salvo com sucesso!', 'success');
          this.router.navigate([`/autores/${data.id}`]);
        },
        error: err => this.mensagemService.exibir(err.error.mensagensErro, 'danger')
      });
    } else {
      this.mensagemService.exibir('Campo obrigatório sem preenchimento!', 'danger');
    }
  }

  cancelar(): void {
    this.router.navigate(['/autores/listar']);
  }

}
