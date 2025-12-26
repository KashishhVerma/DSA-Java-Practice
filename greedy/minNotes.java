import java.util.ArrayList;

public class minNotes {
    public static void main(String[] args) {
        int notes[]={2000,500,100,50,20,10,5,1};
        int amount=590;
        int count=0;
        ArrayList<Integer> ans=new ArrayList<>();
        for(int i=0;i<notes.length;i++){
            if(amount>notes[i]){
                while(amount>=notes[i]){
                    count++;
                    amount-=notes[i];
                    ans.add(notes[i]);

                }
            }
        }
        System.out.println(ans);
        System.out.println(count);
    }
}
