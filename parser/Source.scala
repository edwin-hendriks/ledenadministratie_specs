package com.xlrit.gears.generator.parser

import java.security.MessageDigest
import java.time.Instant
import java.util.HexFormat
import scala.util.parsing.input.{CharSequenceReader, Reader}

import better.files.{File, Resource}

import com.xlrit.gears.generator.util.Files.charset
import com.xlrit.gears.languageserver.FileContent

abstract class Source(val name: String) {
  def ref: String
  def exists: Boolean
  def toCharReader: Reader[Char]
  def contentAsString: String
  def contentAsBytes: Array[Byte] = contentAsString.getBytes("UTF-8")
  def lastModified: Option[Instant]
  def shaHash: String = {
    val bytes = Source.sha256.digest(contentAsBytes)
    HexFormat.of().formatHex(bytes)
  }
}

object Source {
  val sha256: MessageDigest = MessageDigest.getInstance("SHA-256")

  val none: Source = NoneSource

  def fromFile(baseDir: File, file: File): Source = FileSource(file, baseDir.relativize(file).toString)
  def fromFileContent(path: String, fileContent: FileContent): Source = FileContentSource(path, fileContent)
  def fromResource(name: String): Source = ResourceSource(name)
  def fromString(s: String): Source = StringResource(s)

  def fromRef(baseDir: File, ref: String): Source = {
    ref.split(":").toList match {
      case List("file", path)             => FileSource(baseDir / path, path)
      case List("resource", resourceName) => ResourceSource(resourceName)
      case _                              => throw new IllegalArgumentException("Unsupported source reference: " + ref)
    }
  }

  case object NoneSource extends Source("(none)") {
    override def ref             = "none"
    override def exists          = throw new UnsupportedOperationException()
    override def toCharReader    = throw new UnsupportedOperationException()
    override def contentAsString = throw new UnsupportedOperationException()
    override def lastModified    = None
  }

  case class StringResource(s: String) extends Source("(string)") {
    override def ref             = "string"
    override def exists          = true
    override def toCharReader    = new CharSequenceReader(s)
    override def contentAsString = s
    override def lastModified    = None
  }

  case class FileContentSource(path: String, fileContent: FileContent) extends Source(path) {
    override def ref             = "file:" + path
    override def exists          = true
    override def toCharReader    = new CharSequenceReader(fileContent.getText)
    override def contentAsString = fileContent.getText
    override def lastModified    = None
    override def toString        = s"FileContent($path)"
  }

  case class FileSource(file: File, path: String) extends Source(path) {
    override def ref             = "file:" + path
    override def exists          = file.exists
    override def toCharReader    = new CharSequenceReader(file.contentAsString)
    override def contentAsString = file.contentAsString
    override def contentAsBytes  = file.byteArray
    override def lastModified    = Some(file.lastModifiedTime)
    override def toString        = s"FileSource($path)"
  }

  case class ResourceSource(resourceName: String) extends Source(resourceName) {
    private val maybeContent     = Resource.asString(resourceName)
    override def ref             = "resource:" + resourceName
    override def exists          = maybeContent.isDefined
    override def toCharReader    = new CharSequenceReader(contentAsString)
    override def contentAsString = maybeContent.getOrElse(Resource.notFound(resourceName))
    override def lastModified    = None
    override def toString        = s"ResourceSource($resourceName)"
  }
}
