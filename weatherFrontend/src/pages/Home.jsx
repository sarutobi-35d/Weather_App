import Header from "../components/Header";
import SearchBar from "../components/SearchBar";
import WeatherCard from "../components/WeatherCard";
import Forecast from "../components/Forecast";
import Footer from "../components/Footer";

export default function Home(){

    return(
        <>
            <Header />
            <SearchBar />
            <WeatherCard />
            <Forecast />
            <Footer />
        
        </>
    )
}