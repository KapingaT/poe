public class Seriesmodel {
    public String SeriesId;
    public String SeriesName;
    public String SeriesAge;
    public String SeriesNumberOfepisodes;

    public Seriesmodel(String SeriesId,String SeriesName,
                       String SeriesAge,String SeriesNumberOfepisodes){
        this.SeriesId=SeriesId;
        this.SeriesName=SeriesName;
        this.SeriesAge=SeriesAge;
        this.SeriesNumberOfepisodes=SeriesNumberOfepisodes;
    }

    public String getSeriesId() {
        return SeriesId;
    }

    public String getSeriesName() {
        return SeriesName;
    }

    public String getSeriesAge() {
        return SeriesAge;
    }

    public String getSeriesNumberOfepisodes() {
        return SeriesNumberOfepisodes;
    }

    public void setSeriesId(String seriesId) {
        SeriesId = seriesId;
    }

    public void setSeriesName(String seriesName) {
        SeriesName = seriesName;
    }

    public void setSeriesNumberOfepisodes(String seriesNumberOfepisodes){
        SeriesNumberOfepisodes=SeriesNumberOfepisodes;
    }
}
