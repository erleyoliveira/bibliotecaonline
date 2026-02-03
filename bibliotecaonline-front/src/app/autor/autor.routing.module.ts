import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AutorListarComponent } from './listar/autor-listar.component';
import { AutorIncluirComponent } from './incluir/autor-incluir.component';
import { AutorConsultarComponent } from './consultar/autor-consultar.component';

const routes: Routes = [
    { path: '', component: AutorListarComponent },
    { path: 'listar', component: AutorListarComponent },
    { path: 'incluir', component: AutorIncluirComponent },
    { path: ':id', component: AutorConsultarComponent }
];

@NgModule({
    imports: [RouterModule.forChild(routes)],
    exports: [RouterModule]
})
export class AutorRoutingModule { }