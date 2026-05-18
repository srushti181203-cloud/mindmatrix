package com.budakattu.sante.domain.repository

import com.budakattu.sante.data.local.entity.FamilyEntity
import kotlinx.coroutines.flow.Flow

interface FamilyRepository {
    fun getAllFamilies(): Flow<List<FamilyEntity>>
    fun getFamilyById(familyId: Int): Flow<FamilyEntity>
}
