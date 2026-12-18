# This software is a part of isar demo.
# Copyright (c) Siemens AG, 2026
#
# SPDX-License-Identifier: MIT

DESCRIPTION = "Add WFX SSL certificates and OIDC certificates file"
MAINTAINER = "Konrad Schwarz <konrad.schwarz@siemens.com>"

inherit dpkg-raw

WFX_CAFILE_HOST ?= "ca.pem"
SRC_URI = " \
    file://${WFX_CAFILE_HOST} \
    file://swupdate-wfx-secured.tmpfiles \
    file://postinst.tmpl \
    "

# host[:port] as seen in WFX_URL, without scheme
WFX_HOST ?= "wfx.test:8443"
WFX_IDENTITY_PROVIDER ?= "https://authelia.test:8443/api/oidc/token"
WFX_CLIENT_SECRET ?= ""

TEMPLATE_FILES += "postinst.tmpl"
TEMPLATE_VARS += "WFX_HOST WFX_IDENTITY_PROVIDER WFX_DEVICE_ID WFX_CLIENT_SECRET"

# the credential helper is shipped by the swupdate package
DEBIAN_DEPENDS = "swupdate"

do_install[cleandirs] += "${D}/etc/swupdate"

do_install:prepend() {
    if [ -z "${WFX_DEVICE_ID}" ]
    then bbfatal "WFX_DEVICE_ID must be set"
    fi
    if [ -z "${WFX_CLIENT_SECRET}" ]
    then bbfatal "WFX_CLIENT_SECRET must be set"
    fi
}

do_install() {
    install -m 0644 ${WORKDIR}/ca.pem ${D}/etc/swupdate/
}
