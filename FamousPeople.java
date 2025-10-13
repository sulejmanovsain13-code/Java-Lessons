public class FamousPeople {
    public static void main(String[] args) {
        Famous_People fp1 = new Famous_People();
        Famous_People fp2 = new Famous_People();
        Famous_People fp3 = new Famous_People();
        
        fp1.names = "Ronaldo";
        fp1.country = "Portugal";
        fp1.ages = 39;
        fp1.profession = "Football player";
        fp1.isActive = true;
        fp1.award = "Ballon_d'or";
        fp1.work();
    
        fp2.names = "Leonardo Di Caprio";
        fp2.country = "USA";
        fp2.ages = 49;
        fp2.profession = "Actor";
        fp2.isActive = true;
        fp2.award = "Oscar";
        fp2.work();

        fp3.names = "Elon Musk";
        fp3.country = "USA";
        fp3.ages = 53;
        fp3.profession = "Entrepreneur";
        fp3.isActive = true;
        fp3.award = "Heinlein Prize for Advances in Space Commercialization";
        fp3.work();
    }
}







class Famous_People{
    String names;
    String country;
    int ages;
    String profession;
    String award;
    boolean isActive;

    void work(){
        System.out.println(names +  " is a " + profession + ".");
    }
}           
        
    

