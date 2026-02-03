import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { AssuntoService } from '../assunto.service';
import { Router } from '@angular/router';
import { Assunto } from '../dto/assunto';
import { MensagemService } from 'src/app/shared/components/mensagem/mensagem.service';

@Component({
  selector: 'app-assunto-incluir',
  templateUrl: './assunto-incluir.component.html',
  styleUrls: ['./assunto-incluir.component.scss']
})
export class AssuntoIncluirComponent {

  protected assuntoForm: FormGroup;

  constructor(private assuntoService: AssuntoService,
              private mensagemService: MensagemService,
              private formBuilder: FormBuilder,
              private router: Router) {
    this.assuntoForm = this.formBuilder.group({
      id: [{ value: '', disabled: true }, Validators.required],
      descricao: ['', [Validators.required, Validators.maxLength(20)]]
    });
  }

  salvar(): void {
    if (this.assuntoForm.valid) {
      const assunto: Assunto = this.assuntoForm.getRawValue();

      this.assuntoService.incluir(assunto).subscribe({
        next: data => {
          this.mensagemService.exibir('Assunto salvo com sucesso!', 'success')
          this.router.navigate([`/assuntos/${data.id}`]);
        },
        error: err => this.mensagemService.exibir(err.error.mensagensErro, 'danger')
      });
    } else {
      this.mensagemService.exibir('Campo obrigatório sem preenchimento!', 'danger');
    }
  }

  cancelar(): void {
    this.router.navigate(['/assuntos/listar']);
  }

}
