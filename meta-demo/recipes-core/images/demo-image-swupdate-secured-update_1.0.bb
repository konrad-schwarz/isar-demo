# This software is a part of isar demo.
# Copyright (c) Siemens AG, 2026
#
# SPDX-License-Identifier: MIT

## image with secured SWUpdate configured

# base config on meta-demo/recipes-core/images/demo-image-swupdate-secured.inc
require recipes-core/images/demo-image-swupdate-secured.inc

IMAGE_PREINSTALL += "cowsay"
IMAGE_PREINSTALL += "python3-torch"
