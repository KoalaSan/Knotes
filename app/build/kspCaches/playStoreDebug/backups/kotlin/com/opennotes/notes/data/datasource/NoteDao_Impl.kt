package com.opennotes.notes.`data`.datasource

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class NoteDao_Impl(
  __db: RoomDatabase,
) : NoteDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfNoteEntity: EntityInsertAdapter<NoteEntity>

  private val __deleteAdapterOfNoteEntity: EntityDeleteOrUpdateAdapter<NoteEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfNoteEntity = object : EntityInsertAdapter<NoteEntity>() {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `Note` (`title`,`content`,`createdAt`,`updatedAt`,`color`,`isPinned`,`reminderTime`,`repeatInterval`,`repeatUnit`,`id`) VALUES (?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: NoteEntity) {
        statement.bindText(1, entity.title)
        statement.bindText(2, entity.content)
        statement.bindLong(3, entity.createdAt)
        statement.bindLong(4, entity.updatedAt)
        statement.bindLong(5, entity.color.toLong())
        val _tmp: Int = if (entity.isPinned) 1 else 0
        statement.bindLong(6, _tmp.toLong())
        val _tmpReminderTime: Long? = entity.reminderTime
        if (_tmpReminderTime == null) {
          statement.bindNull(7)
        } else {
          statement.bindLong(7, _tmpReminderTime)
        }
        val _tmpRepeatInterval: Long? = entity.repeatInterval
        if (_tmpRepeatInterval == null) {
          statement.bindNull(8)
        } else {
          statement.bindLong(8, _tmpRepeatInterval)
        }
        val _tmpRepeatUnit: String? = entity.repeatUnit
        if (_tmpRepeatUnit == null) {
          statement.bindNull(9)
        } else {
          statement.bindText(9, _tmpRepeatUnit)
        }
        val _tmpId: Int? = entity.id
        if (_tmpId == null) {
          statement.bindNull(10)
        } else {
          statement.bindLong(10, _tmpId.toLong())
        }
      }
    }
    this.__deleteAdapterOfNoteEntity = object : EntityDeleteOrUpdateAdapter<NoteEntity>() {
      protected override fun createQuery(): String = "DELETE FROM `Note` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: NoteEntity) {
        val _tmpId: Int? = entity.id
        if (_tmpId == null) {
          statement.bindNull(1)
        } else {
          statement.bindLong(1, _tmpId.toLong())
        }
      }
    }
  }

  public override suspend fun insertNote(note: NoteEntity): Long = performSuspending(__db, false,
      true) { _connection ->
    val _result: Long = __insertAdapterOfNoteEntity.insertAndReturnId(_connection, note)
    _result
  }

  public override suspend fun insertAll(notes: List<NoteEntity>): Unit = performSuspending(__db,
      false, true) { _connection ->
    __insertAdapterOfNoteEntity.insert(_connection, notes)
  }

  public override suspend fun deleteNote(note: NoteEntity): Unit = performSuspending(__db, false,
      true) { _connection ->
    __deleteAdapterOfNoteEntity.handle(_connection, note)
  }

  public override fun getNotes(): Flow<List<NoteEntity>> {
    val _sql: String = "SELECT * FROM Note"
    return createFlow(__db, false, arrayOf("Note")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfContent: Int = getColumnIndexOrThrow(_stmt, "content")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfUpdatedAt: Int = getColumnIndexOrThrow(_stmt, "updatedAt")
        val _columnIndexOfColor: Int = getColumnIndexOrThrow(_stmt, "color")
        val _columnIndexOfIsPinned: Int = getColumnIndexOrThrow(_stmt, "isPinned")
        val _columnIndexOfReminderTime: Int = getColumnIndexOrThrow(_stmt, "reminderTime")
        val _columnIndexOfRepeatInterval: Int = getColumnIndexOrThrow(_stmt, "repeatInterval")
        val _columnIndexOfRepeatUnit: Int = getColumnIndexOrThrow(_stmt, "repeatUnit")
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _result: MutableList<NoteEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: NoteEntity
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpContent: String
          _tmpContent = _stmt.getText(_columnIndexOfContent)
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          val _tmpUpdatedAt: Long
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt)
          val _tmpColor: Int
          _tmpColor = _stmt.getLong(_columnIndexOfColor).toInt()
          val _tmpIsPinned: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsPinned).toInt()
          _tmpIsPinned = _tmp != 0
          val _tmpReminderTime: Long?
          if (_stmt.isNull(_columnIndexOfReminderTime)) {
            _tmpReminderTime = null
          } else {
            _tmpReminderTime = _stmt.getLong(_columnIndexOfReminderTime)
          }
          val _tmpRepeatInterval: Long?
          if (_stmt.isNull(_columnIndexOfRepeatInterval)) {
            _tmpRepeatInterval = null
          } else {
            _tmpRepeatInterval = _stmt.getLong(_columnIndexOfRepeatInterval)
          }
          val _tmpRepeatUnit: String?
          if (_stmt.isNull(_columnIndexOfRepeatUnit)) {
            _tmpRepeatUnit = null
          } else {
            _tmpRepeatUnit = _stmt.getText(_columnIndexOfRepeatUnit)
          }
          val _tmpId: Int?
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null
          } else {
            _tmpId = _stmt.getLong(_columnIndexOfId).toInt()
          }
          _item =
              NoteEntity(_tmpTitle,_tmpContent,_tmpCreatedAt,_tmpUpdatedAt,_tmpColor,_tmpIsPinned,_tmpReminderTime,_tmpRepeatInterval,_tmpRepeatUnit,_tmpId)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getNoteById(id: Int): NoteEntity? {
    val _sql: String = "SELECT * FROM Note WHERE id=?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id.toLong())
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfContent: Int = getColumnIndexOrThrow(_stmt, "content")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfUpdatedAt: Int = getColumnIndexOrThrow(_stmt, "updatedAt")
        val _columnIndexOfColor: Int = getColumnIndexOrThrow(_stmt, "color")
        val _columnIndexOfIsPinned: Int = getColumnIndexOrThrow(_stmt, "isPinned")
        val _columnIndexOfReminderTime: Int = getColumnIndexOrThrow(_stmt, "reminderTime")
        val _columnIndexOfRepeatInterval: Int = getColumnIndexOrThrow(_stmt, "repeatInterval")
        val _columnIndexOfRepeatUnit: Int = getColumnIndexOrThrow(_stmt, "repeatUnit")
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _result: NoteEntity?
        if (_stmt.step()) {
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpContent: String
          _tmpContent = _stmt.getText(_columnIndexOfContent)
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          val _tmpUpdatedAt: Long
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt)
          val _tmpColor: Int
          _tmpColor = _stmt.getLong(_columnIndexOfColor).toInt()
          val _tmpIsPinned: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsPinned).toInt()
          _tmpIsPinned = _tmp != 0
          val _tmpReminderTime: Long?
          if (_stmt.isNull(_columnIndexOfReminderTime)) {
            _tmpReminderTime = null
          } else {
            _tmpReminderTime = _stmt.getLong(_columnIndexOfReminderTime)
          }
          val _tmpRepeatInterval: Long?
          if (_stmt.isNull(_columnIndexOfRepeatInterval)) {
            _tmpRepeatInterval = null
          } else {
            _tmpRepeatInterval = _stmt.getLong(_columnIndexOfRepeatInterval)
          }
          val _tmpRepeatUnit: String?
          if (_stmt.isNull(_columnIndexOfRepeatUnit)) {
            _tmpRepeatUnit = null
          } else {
            _tmpRepeatUnit = _stmt.getText(_columnIndexOfRepeatUnit)
          }
          val _tmpId: Int?
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null
          } else {
            _tmpId = _stmt.getLong(_columnIndexOfId).toInt()
          }
          _result =
              NoteEntity(_tmpTitle,_tmpContent,_tmpCreatedAt,_tmpUpdatedAt,_tmpColor,_tmpIsPinned,_tmpReminderTime,_tmpRepeatInterval,_tmpRepeatUnit,_tmpId)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun searchNotes(query: String): Flow<List<NoteEntity>> {
    val _sql: String =
        "SELECT * FROM Note WHERE title LIKE '%' || ? || '%' OR content LIKE '%' || ? || '%'"
    return createFlow(__db, false, arrayOf("Note")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, query)
        _argIndex = 2
        _stmt.bindText(_argIndex, query)
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfContent: Int = getColumnIndexOrThrow(_stmt, "content")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfUpdatedAt: Int = getColumnIndexOrThrow(_stmt, "updatedAt")
        val _columnIndexOfColor: Int = getColumnIndexOrThrow(_stmt, "color")
        val _columnIndexOfIsPinned: Int = getColumnIndexOrThrow(_stmt, "isPinned")
        val _columnIndexOfReminderTime: Int = getColumnIndexOrThrow(_stmt, "reminderTime")
        val _columnIndexOfRepeatInterval: Int = getColumnIndexOrThrow(_stmt, "repeatInterval")
        val _columnIndexOfRepeatUnit: Int = getColumnIndexOrThrow(_stmt, "repeatUnit")
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _result: MutableList<NoteEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: NoteEntity
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpContent: String
          _tmpContent = _stmt.getText(_columnIndexOfContent)
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          val _tmpUpdatedAt: Long
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt)
          val _tmpColor: Int
          _tmpColor = _stmt.getLong(_columnIndexOfColor).toInt()
          val _tmpIsPinned: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsPinned).toInt()
          _tmpIsPinned = _tmp != 0
          val _tmpReminderTime: Long?
          if (_stmt.isNull(_columnIndexOfReminderTime)) {
            _tmpReminderTime = null
          } else {
            _tmpReminderTime = _stmt.getLong(_columnIndexOfReminderTime)
          }
          val _tmpRepeatInterval: Long?
          if (_stmt.isNull(_columnIndexOfRepeatInterval)) {
            _tmpRepeatInterval = null
          } else {
            _tmpRepeatInterval = _stmt.getLong(_columnIndexOfRepeatInterval)
          }
          val _tmpRepeatUnit: String?
          if (_stmt.isNull(_columnIndexOfRepeatUnit)) {
            _tmpRepeatUnit = null
          } else {
            _tmpRepeatUnit = _stmt.getText(_columnIndexOfRepeatUnit)
          }
          val _tmpId: Int?
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null
          } else {
            _tmpId = _stmt.getLong(_columnIndexOfId).toInt()
          }
          _item =
              NoteEntity(_tmpTitle,_tmpContent,_tmpCreatedAt,_tmpUpdatedAt,_tmpColor,_tmpIsPinned,_tmpReminderTime,_tmpRepeatInterval,_tmpRepeatUnit,_tmpId)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
