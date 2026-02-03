import { Assunto } from "src/app/assunto/dto/assunto";
import { Autor } from "src/app/autor/dto/autor";

export interface Livro {
    id?: number;
    titulo: string;
    editora: string;
    edicao: number;
    anoPublicacao: number;
    valor: number;
    autores: Autor[];
    assuntos: Assunto[];
}