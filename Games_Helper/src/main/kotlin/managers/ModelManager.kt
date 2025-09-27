package managers

import org.apache.jena.rdf.model.Model
import org.apache.jena.riot.RDFDataMgr

class ModelManager {

    companion object {
        fun getModel(path: String): Model = RDFDataMgr.loadModel(path)

    }

}