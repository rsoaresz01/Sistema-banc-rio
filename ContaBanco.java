
public class ContaBanco
{
        
    public int numConta;
    protected String tipo;
    private String dono;
    private float saldo;
    private boolean status;
    public float v;
    
      public ContaBanco() {
        saldo =0;
        status=false;
    }
    
    
        public void setNumConta(int n){
            numConta=n;
        }
        public int getNumConta(){
            return numConta;
        }
        public void setTipo(String t){
            tipo=t;
        }
        public String getTipo(){
            return tipo;
        }
        public void setDono(String d){
            dono=d;
        }
        public String getDono(){
            return dono;
        }
        public void setSaldo(float s){
            saldo=s;
        }
        public float getSaldo(){
            return saldo;
        }
        public void setStatus(boolean st){
            status=st;
        }
        public boolean getStatus(){
            return status;
        }
        
        public void abrirConta(String t) {
            this.setTipo(t);
            this.setStatus(true);
            if (t.equals("CC")) {
                saldo = 50.0f;
            } else if (t.equals("CP")) {
                saldo = 150.0f;
            }
        }
        public void fecharConta(){
            if(saldo>0){
                System.out.println("A conta tem dinheiro");
            }else if(saldo<0){
                System.out.println("A conta está em débito");
            }else{
                this.setStatus(false);
                System.out.println("Conta fechada com sucesso!");

            }
        }
            
         public void depositar(int v){
            if(status = true){
                this.setSaldo (getSaldo() + v);
            }else{
                System.out.println("Impossivel deppositar");
            }
         }
        
        public void sacar(int v) {
            if(status == true && saldo >=v){
                this.setSaldo(getSaldo()-v);
            }else{
                System.out.println("Impossivel sacar");
            }
        }
        
        public void pagarMensal(){
            
            if (tipo=="CC"){
                v=12.0f;
            }else if(tipo=="CP"){
                v=0.0f;
                System.out.println("não é preciso paagr");
            }
            if(status = true && saldo>=0){
                setSaldo(getSaldo()-v);
            }else{
                System.out.println("impossivel pagar");
            }
        
        }
	}
