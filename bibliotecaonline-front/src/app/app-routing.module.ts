import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

const routes: Routes = [
    { path: '', redirectTo: '/livros', pathMatch: 'full' },
    { path: 'livros', loadChildren: () => import('./livro/livro.module').then(m => m.LivroModule) },
    { path: 'autores', loadChildren: () => import('./autor/autor.module').then(m => m.AutorModule) },
    { path: 'assuntos', loadChildren: () => import('./assunto/assunto.module').then(m => m.AssuntoModule) }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
