public class HotCocoa{
    private static final String[] MENU = {"Marshmallow", "Peppermint", "White chocolate", "Dark Chocolate", "Masala Chai", "Mexican Cinnamon"};
    private String flavour;
    private boolean tileSelected;
    
    public HotCocoa(String flavour){
        this.flavour = flavour;
        this.tileSelected = false;
    }

    public static HotCocoa getRandomCocoa(){
        String randomFlavour = MENU[(int)(Math.random() * MENU.length)];
        return new HotCocoa(randomFlavour);
    }

    public String getFlavour(){
        return this.flavour;
    }

    public boolean isTileSelected(){
        return this.tileSelected;
    }

    public void setTileSelected(boolean selected){
        this.tileSelected = selected;
    }
}