

public class aula09-classeAtributos {
    public static void main{String [] args }{
        Carro09 meuCarro = new Carro09();
        meuCarro.modelo = "Sonata";
        meuCarro.cor = "preto";
        meuCarro.ano = "2018";

        Carro09 meuCarro2 = new Carro09();
        meuCarro2.modelo  = "corola";
        meuCarro2.cor = "branco";
        meuCarro2.ano = "2020";

        System.out.println("Carro criado" + meuCarro.modelo +""+ meuCarro.cor);
    }
}