import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AutorRoutingModule } from './autor.routing.module';
import { AutorListarComponent } from './listar/autor-listar.component';
import { AutorIncluirComponent } from './incluir/autor-incluir.component';
import { AutorConsultarComponent } from './consultar/autor-consultar.component';
import { ReactiveFormsModule } from '@angular/forms';
import { SharedModule } from '../shared/shared.module';

@NgModule({
    declarations: [
        AutorListarComponent,
        AutorIncluirComponent,
        AutorConsultarComponent
    ],
    imports: [
        CommonModule,
        AutorRoutingModule,
        ReactiveFormsModule,
        SharedModule
    ]
})
export class AutorModule { }