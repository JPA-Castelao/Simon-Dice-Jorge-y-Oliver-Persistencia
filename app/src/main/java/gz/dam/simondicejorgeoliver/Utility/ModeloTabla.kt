package gz.dam.simondicejorgeoliver.Utility

import android.content.ContentValues.TAG
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.provider.BaseColumns
import android.util.Log

object ModeloTabla {
    object CreacionTabla : BaseColumns {
        const val TABLE_NAME = "nombreTabla"
        const val COLUMN_NAME_PUNTUACION = "puntuacion"
        const val COLUMN_NAME_FECHA = "fecha"
    }


    private const val SQL_CREATE_ENTRIES =
        "CREATE TABLE ${CreacionTabla.TABLE_NAME} (+" +
                "${BaseColumns._ID} INTEGER PRIMARY KEY," +
                "${CreacionTabla.COLUMN_NAME_PUNTUACION} INTEGER," +
                "${CreacionTabla.COLUMN_NAME_FECHA} DATE)"

    private const val SQL_DELETE_ENTRIES =
        "DROP TABLE IF EXISTS ${ModeloTabla.CreacionTabla.TABLE_NAME}"


    class CreacionTablaHelper(context: Context) : SQLiteOpenHelper(
        context, DATABASE_NAME, null
                DATABASE_VERSION
    ) {
        override fun onCreate(db: SQLiteDatabase){
            db.execSQL(SQL_CREATE_ENTRIES)
        }




    }

}



