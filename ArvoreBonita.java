public class ArvoreBonita{
    public static void main(String[]args){
        TipoArvore a1 = new TipoArvore();
        a1.modelo = "noruega";
        a1.cor = "colorido";
        a1.posicao = 1;
        a1.flores = "cerejeira";
        a1.ligar();
        a1.atual();
        a1.acender();

        TipoArvore a2 = new TipoArvore();
        a2.modelo = "espanha";
        a2.cor = "vermelho";
        a2.flores = "margarida";
        a2.desligado();
        a2.atual();
        a2.acender();
        
        
    }
}