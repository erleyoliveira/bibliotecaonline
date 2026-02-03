import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Livro } from './dto/livro';
import { RespostaPaginada } from '../shared/dto/resposta-paginada';

@Injectable({
    providedIn: 'root'
})
export class LivroService {
    
    private apiUrl = environment.apiUrl + '/livro';

    constructor(private httpClient: HttpClient) { }

    listar(pagina: number): Observable<RespostaPaginada<Livro>> {
            const params = new HttpParams()
                .set('page', pagina)
                .set('size', '8');
            
        return this.httpClient.get<RespostaPaginada<Livro>>(this.apiUrl, { params });
    }

    consultar(id: number): Observable<Livro> {
        return this.httpClient.get<Livro>(`${this.apiUrl}/${id}`);
    }

    incluir(livro: Livro): Observable<Livro> {
        return this.httpClient.post<Livro>(this.apiUrl, livro);
    }

    alterar(id: number, livro: Livro): Observable<Livro> {
        return this.httpClient.put<Livro>(`${this.apiUrl}/${id}`, livro);
    }

    excluir(id: number): Observable<void> {
        return this.httpClient.delete<void>(`${this.apiUrl}/${id}`);
    }

}