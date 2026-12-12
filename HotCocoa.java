public class HotCocoa{
    private static final String[] MENU = {"Marshmallow", "Peppermint", "White chocolate", "Dark Chocolate", "Masala Chai", "Mexican Cinnamon"};
    private String flavour;
    private boolean tileSelected;

    public int flashFrames = 0;
    public boolean flashCorrect;
    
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

    public void startFlash(boolean correct){
        flashCorrect = correct;
        flashFrames = 30; // half a second at 60 frames per second
        tileSelected = false;
    }

    public boolean isFlashing(){
        return flashFrames > 0;
    }

    // Called every frame by Board.update(). Returns true the frame the flash ends.
    public boolean update(){
        if (flashFrames > 0){
            flashFrames--;
            return flashFrames == 0;
        }
    return false;
    }

    // Draws the tile with its top-left corner at (x, y).
    void show(float x, float y, float size){
        drawTileImage(flavor, x, y, size);
        
        // Bianca's overlays are 72x72 for a 64x64 tile, drawn 4 px up and left.
        float pad = size / 16;
        PImage overlay = null;
        if (isFlashing()) {
            overlay = flashCorrect ? overlayCorrect : overlayWrong;
        } else if (tileSelected) {
            overlay = overlaySelected;
        }

        if (overlay != null) {
            image(overlay, x - pad, y - pad, size + 2 * pad, size + 2 * pad);
        } else if (isFlashing() || tileSelected) {
            // Placeholder outline if the overlay image is missing.
            noFill();
            strokeWeight(5);
            stroke(isFlashing() ? (flashCorrect ? PINE : CANDY_RED) : GOLD);
            rect(x - pad, y - pad, size + 2 * pad, size + 2 * pad, 12);
            noStroke();
        }
      }
}
