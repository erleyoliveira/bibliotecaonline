import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AssuntoRoutingModule } from './assunto.routing.module';
import { AssuntoConsultarComponent } from './consultar/assunto-consultar.component';
import { AssuntoListarComponent } from './listar/assunto-listar.component';
import { AssuntoIncluirComponent } from './incluir/assunto-incluir.component';
import { SharedModule } from '../shared/shared.module';
import { ReactiveFormsModule } from '@angular/forms';

@NgModule({
    declarations: [
        AssuntoConsultarComponent,
        AssuntoListarComponent,
        AssuntoIncluirComponent
    ],
    imports: [
        CommonModule,
        AssuntoRoutingModule,
        ReactiveFormsModule,
        SharedModule
    ]
})
export class AssuntoModule { }