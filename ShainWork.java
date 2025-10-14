public class ShainWork{
	public static void main(String args[]){
		//Известные люди

	 Service n1 = new Service();
	 n1.setName("ronaldo");
	 n1.sdelatBolshimi();
	 n1.sdelatMalenkimi();


	}
}
 class Service{

 	private String name;

 	public String getName(){return name;}
           public void setName(String str){
            name = str;
        }
    public void sdelatBolshimi(){
    	String rezultat = "";
    	for(int i=0; i<name.length(); i++){
    	char simvol = name.charAt(i);
    	if(simvol>='a' && simvol<='z'){
    		simvol = (char)(simvol - 32);
    	}
    	rezultat= rezultat+simvol;
    }
 	    System.out.println(rezultat);
    }
        public void sdelatMalenkimi(){
    	String rezultat = "";
    	for(int i=0; i<name.length(); i++){
    	char simvol = name.charAt(i);
    	if(simvol>='A' && simvol<='Z'){
    		simvol = (char)(simvol + 32);
    	}
    	rezultat= rezultat+simvol;
    }
    System.out.println(rezultat);
 	}

}