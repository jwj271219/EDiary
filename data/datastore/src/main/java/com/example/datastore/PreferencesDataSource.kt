package com.example.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.model.LockType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private object PreferencesKeys {
    val LOCK_TYPE = stringPreferencesKey("lockType")
    val IS_LOGIN = booleanPreferencesKey("isLogin")
}

class PreferencesDataSource(
    private val dataStore: DataStore<Preferences>
){
    val lockType: Flow<LockType> = dataStore.data.map{
        pref -> LockType.valueOf(pref[PreferencesKeys.LOCK_TYPE] ?: LockType.NONE.name)
    }

    val isLogin: Flow<Boolean> = dataStore.data.map{
        pref -> pref[PreferencesKeys.IS_LOGIN] ?: false
    }

    suspend fun setLockType(lockType: LockType){
        dataStore.edit{
            pref -> pref[PreferencesKeys.LOCK_TYPE] = lockType.name
        }
    }

    suspend fun setIsLogin(isLogin: Boolean){
        dataStore.edit{
            pref -> pref[PreferencesKeys.IS_LOGIN] = isLogin
        }
    }
}