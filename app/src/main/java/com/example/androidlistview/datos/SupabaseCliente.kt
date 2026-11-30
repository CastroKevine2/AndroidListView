package com.example.androidlistview.datos

import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.PropertyConversionMethod

/**
 * Cliente único de Supabase compartido por toda la aplicación.
 *
 * Se usa únicamente la **Publishable Key** (pública) y la política de lectura
 * pública ya configurada en la base de datos. No se utiliza ninguna
 * Secret Key ni service_role, y la aplicación solo realiza consultas SELECT.
 */
object SupabaseCliente {

    const val URL = "https://lrqfzcaqndhuibtywyqy.supabase.co"
    const val CLAVE = "sb_publishable_VFsw9KFgZ7tdpcWr0-6z_g_Vmlnn4QF"

    /** Instancia perezosa: se crea una sola vez y se reutiliza. */
    val cliente: SupabaseClient by lazy {
        createSupabaseClient(supabaseUrl = URL, supabaseKey = CLAVE) {
            install(Postgrest) {
                // Los nombres de las propiedades ya coinciden con las columnas.
                propertyConversionMethod = PropertyConversionMethod.NONE
            }
        }
    }
}
