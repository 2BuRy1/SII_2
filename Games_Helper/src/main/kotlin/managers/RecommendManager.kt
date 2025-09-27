package managers

import org.apache.jena.query.QueryExecutionFactory
import org.apache.jena.rdf.model.Model

class RecommendManager {

    private val NS = "http://www.semanticweb.org/montana/ontologies/2025/8/untitled-ontology-8/"


    fun recommend(model: Model, age: String, genres: List<String>): List<String> {

        val genresValues = genres.joinToString(separator = " ") { ":$it" }

        val q = """
            PREFIX : <$NS>
            SELECT ?g WHERE {
              ?g a :Game ;
                 :suitableFor :$age ;
                 :hasGenre ?genre .
              VALUES ?genre { $genresValues }
            }
        """.trimIndent()

        return QueryExecutionFactory.create(q, model).use { qe ->
            qe.execSelect()
                .asSequence()
                .map { it["g"].toString() }
                .map { it.removePrefix(NS) }
                .toList()
        }
    }
}