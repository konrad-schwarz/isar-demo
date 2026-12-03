# This software is a part of isar demo.
# Copyright (c) Siemens AG, 2025
#
# SPDX-License-Identifier: MIT

## image with SWUpdate with secured WFX configured

# base config on meta-demo/recipes-core/images/demo-image-wfx-secured.inc
require recipes-core/images/demo-image-wfx-secured.inc

IMAGE_PREINSTALL += "cowsay"
