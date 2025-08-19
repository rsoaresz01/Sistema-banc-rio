public class ProgramaPrincipal {


	public static void main(String[] args) {

		ContaBanco conta1 =  new ContaBanco();
        
        conta1.setNumConta(900);
        conta1.setDono("Maria Eduarda");
        conta1.abrirConta("CC");
        
        
        System.out.println("Número da conta: "+ conta1.getNumConta());
        System.out.println("Usuario: "+ conta1.getDono());
        System.out.println("Conta: "+ conta1.getTipo());
        System.out.println("Status: "+ conta1.getStatus());
        
        System.out.println("Saldo: "+conta1.getSaldo());;
        
        conta1.sacar(50);
        
        System.out.println("O seu novo saldo é: "+ conta1.getSaldo());
        
        conta1.depositar(1000);
        System.out.println("O seu novo saldo é: "+ conta1.getSaldo());
    
        conta1.pagarMensal();
        System.out.println("O seu novo saldo é: "+ conta1.getSaldo());

    }
	}
