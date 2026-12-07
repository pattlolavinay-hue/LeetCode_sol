class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int c=0, cndy = 0;
        numChildren++;
        while(numAdults>0 || numChildren>0){
            cndy = 12;
            if(numAdults>0){
                if(numAdults-4 >= 0){
                    numAdults -= 4;
                    cndy -= 4;
                }else{
                    cndy -= numAdults;
                    numAdults = 0;
                }
            }
            if(numChildren > 0){
                if(cndy == 8){
                    if(numChildren-8 >= 0){
                        numChildren -= 8;
                        cndy -= 8;
                        if(numChildren==0) break;
                    }else{
                        cndy -= numChildren;
                        numChildren = 0;
                    }
                }else{
                    if(numChildren-cndy >= 0){
                        numChildren -= cndy;
                        if(numChildren==0) break;
                    }else{
                        cndy -= numChildren;
                        numChildren = 0;
                    }
                }
            }
            if(numAdults > 0 && cndy > 0){
                numAdults -= Math.min(numAdults, cndy);
            }
            if(numChildren == 0) return c;
            c += 5;
        }
        return c;
    }
}