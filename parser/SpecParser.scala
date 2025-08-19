package com.xlrit.gears.generator.parser

import com.xlrit.gears.generator.R
import com.xlrit.gears.generator.sn.Spec

trait SpecParser {
  def parseSpec(source: Source): R[Spec]
}
