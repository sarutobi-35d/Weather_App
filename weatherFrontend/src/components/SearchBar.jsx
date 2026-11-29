export default function SearchBar(){
    return(
        <div className="search-container">

            <h1>Découvrez la météo de votre ville</h1>

            <form className="search-form">

                <input type="text" placeholder="Rechercher une ville..." />

                <button type="submit">Rechercher</button>

            </form>
            
        </div>
    )
}