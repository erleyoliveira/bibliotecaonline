import { Component } from '@angular/core';

@Component({
  selector: 'app-menulateral',
  templateUrl: './menulateral.component.html',
  styleUrls: ['./menulateral.component.scss']
})
export class MenulateralComponent {

  protected menus = [
    { nome: 'Livros', rota: '/livros', icone: 'book' },
    { nome: 'Autores', rota: '/autores', icone: 'person' },
    { nome: 'Assuntos', rota: '/assuntos', icone: 'card-list' }
  ];

}
