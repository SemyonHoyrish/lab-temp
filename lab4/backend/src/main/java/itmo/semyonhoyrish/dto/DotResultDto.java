package itmo.semyonhoyrish.dto;

public class DotResultDto extends DotDto {

    private boolean hit;

    public DotResultDto() {}
    public DotResultDto(String x, String y, String r, boolean hit) {
        super(x, y, r);
        this.hit = hit;
    }

    public boolean getHit() {
        return this.hit;
    }

    public void setHit(boolean hit) {
        this.hit = hit;
    }

}
