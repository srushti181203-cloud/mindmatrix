package com.budakattu.sante.data.repository

import com.budakattu.sante.data.local.dao.FamilyDao
import com.budakattu.sante.data.local.entity.FamilyEntity
import com.budakattu.sante.domain.repository.FamilyRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FamilyRepositoryImpl @Inject constructor(
    private val familyDao: FamilyDao
) : FamilyRepository {
    override fun getAllFamilies(): Flow<List<FamilyEntity>> = familyDao.getAllFamilies()

    override fun getFamilyById(familyId: Int): Flow<FamilyEntity> = familyDao.getFamilyById(familyId)
}
