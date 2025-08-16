package Learning;

public class tryinterface {


    public static void main(String[] args) {

        cicl cc = new cicl();
        cc.area(4);
        cc.boundry(4,5);
    }
}

interface shp {
    void area(int a ) ;
}

interface circum {
    void boundry(int l , int b ) ;
}


class cir implements shp , circum {
    @Override
    public void area(int a) {

    }

    @Override
    public void boundry(int l , int b ) {

    }
}






abstract class circumference{
    abstract void boundry(int l , int b);
}


abstract class  shpe  {
    abstract void area(int a ) ;
}

  class cicl extends  shpe implements circum{
    @Override
    public void area(int a) {

    }

    @Override
    public void boundry(int l, int b) {

    }
}


