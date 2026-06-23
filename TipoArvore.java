public class TipoArvore {
    String modelo;
    String cor;
    String flores;
    int posicao;
    boolean ligado;
    void atual(){
        System.out.println("modelo: "+this.modelo);
        System.out.println("cor: "+this.cor);
        System.out.println("flores: "+this.flores);
        System.out.println("posição: "+this.posicao);
        System.out.println("está ligado? " + this.ligado);
    }
    void acender(){
        if (this.ligado == true) {
            System.out.println("estou acesso!");
        }else{
            System.out.println("estou apagado!");
        }
    }
    void ligar(){
        this.ligado=true;

    }
    void desligado(){
        this.ligado = false;
    }
    
}
