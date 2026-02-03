import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { AssuntoService } from '../assunto.service';
import { ActivatedRoute, Router } from '@angular/router';
import { Assunto } from '../dto/assunto';
import { MensagemService } from 'src/app/shared/components/mensagem/mensagem.service';

@Component({
  selector: 'app-assunto-consultar',
  templateUrl: './assunto-consultar.component.html',
  styleUrls: ['./assunto-consultar.component.scss']
})
export class AssuntoConsultarComponent {

  protected assuntoForm: FormGroup;

  constructor(private assuntoService: AssuntoService,
              private mensagemService: MensagemService,
              private route: ActivatedRoute,
              private formBuilder: FormBuilder,
              private router: Router) {
    this.assuntoForm = this.formBuilder.group({
      id: [{ value: '', disabled: true }, Validators.required],
      descricao: ['', [Validators.required, Validators.maxLength(20)]]
    });
  }

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');

    if (id) {
      this.assuntoService.consultar(Number(id)).subscribe({
        next: data => this.assuntoForm.patchValue(data),
        error: err => this.mensagemService.exibir(err.error.mensagensErro, 'danger')
      });
    }
  }

  salvar(): void {
    if (this.assuntoForm.valid) {
      const assunto: Assunto = this.assuntoForm.getRawValue();

      this.assuntoService.alterar(assunto.id!, assunto).subscribe({
        next: () => this.mensagemService.exibir('Assunto alterado com sucesso!', 'success'),
        error: err => this.mensagemService.exibir(err.error.mensagensErro, 'danger')
      });
    } else {
      this.mensagemService.exibir('Campo obrigatório sem preenchimento!', 'danger');
    }
  }

  excluir(): void {
    const id = this.assuntoForm.get('id')?.value;

    if (id) {
      this.assuntoService.excluir(id).subscribe({
        next: () => {
          this.mensagemService.exibir('Assunto excluído com sucesso!', 'success');
          this.voltar();
        },
        error: err => this.mensagemService.exibir(err.error.mensagensErro, 'danger')
      });
    }
  }

  voltar(): void {
    this.router.navigate(['/assuntos/listar']);
  }

}
